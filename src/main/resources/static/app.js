// Interface web simples (JS puro). Consome a API de ServidorWeb, que delega tudo à EcommerceFacade.
const $=s=>document.querySelector(s);
const brl=n=>Number(n).toLocaleString('pt-BR',{style:'currency',currency:'BRL'});
const esc=s=>String(s??'').replace(/[&<>"']/g,c=>({'&':'&amp;','<':'&lt;','>':'&gt;','"':'&quot;',"'":'&#39;'}[c]));
const EMOJI={'eletrônicos':'🎧','acessórios':'🖱️','vestuário masculino':'👔','vestuário feminino':'👗','vestuário':'👕'};
const emoji=c=>EMOJI[(c||'').toLowerCase()]||'📦';
const estado={usuario:null,produtos:[],categorias:[],filtro:null,busca:'',carrinho:{itens:[],total:0}};

async function api(caminho,dados){
  const r=await fetch('/api/'+caminho,dados?{method:'POST',headers:{'Content-Type':'application/x-www-form-urlencoded'},body:new URLSearchParams(dados)}:{});
  const j=await r.json();
  if(!r.ok)throw new Error(j.erro||'Não foi possível concluir.');
  return j;
}
let tAviso;function aviso(t){const a=$('#aviso');a.textContent=t;a.classList.add('on');clearTimeout(tAviso);tAviso=setTimeout(()=>a.classList.remove('on'),2600);}
async function tentar(fn){try{await fn();}catch(e){aviso(e.message);}}

// ---------- visualização ampliada da foto ----------
function abrirFoto(url,nome){
  if(!url)return;
  const ampliada=url.includes('images.unsplash.com')?url.replace(/w=\d+/,'w=1200'):url;
  const img=$('#fotoAmpliada');
  img.src=ampliada;
  img.alt=nome||'Foto do produto';
  $('#legendaFoto').textContent=nome||'';
  $('#dlgFoto').showModal();
}
$('#fecharFoto').onclick=()=>$('#dlgFoto').close();
$('#dlgFoto').addEventListener('click',e=>{if(e.target===$('#dlgFoto'))$('#dlgFoto').close();});

// ---------- sessão ----------
function atualizarTopo(){
  const u=estado.usuario;
  $('#rotuloConta').textContent=u?u.nome.split(' ')[0]+' (sair)':'Entrar';
  $('#linkPainel').hidden=!(u&&u.tipo==='FUNCIONARIO');
  $('#contador').textContent=estado.carrinho.itens.reduce((s,i)=>s+i.quantidade,0);
}
async function carregarCarrinho(){
  estado.carrinho=estado.usuario&&estado.usuario.tipo==='CLIENTE'?await api('carrinho'):{itens:[],total:0};
  atualizarTopo();
}
$('#btnConta').onclick=async()=>{
  if(estado.usuario){await api('logout',{});estado.usuario=null;await carregarCarrinho();location.hash='#/';rotear();aviso('Você saiu da conta.');}
  else abrirConta();
};
let modoCadastro=false;
function abrirConta(){modoCadastro=false;ajustarDialogo();$('#erroConta').textContent='';$('#dlgConta').showModal();}
function ajustarDialogo(){
  $('#tituloConta').textContent=modoCadastro?'Criar conta':'Entrar';
  $('#camposCadastro').hidden=!modoCadastro;
  $('#formConta [type=submit]').textContent=modoCadastro?'Criar conta':'Entrar';
  $('#alternarConta').textContent=modoCadastro?'Já tenho conta':'Criar conta';
}
$('#alternarConta').onclick=()=>{modoCadastro=!modoCadastro;ajustarDialogo();};
$('#fecharConta').onclick=()=>$('#dlgConta').close();
$('#formConta').onsubmit=async e=>{
  e.preventDefault();
  const d=Object.fromEntries(new FormData(e.target));
  try{
    const r=await api(modoCadastro?'cadastro':'login',d);
    estado.usuario=r.usuario;$('#dlgConta').close();e.target.reset();
    await carregarCarrinho();rotear();aviso('Olá, '+r.usuario.nome+'!');
  }catch(err){$('#erroConta').textContent=err.message;}
};

// ---------- catálogo ----------
function filtrados(){
  const b=estado.busca.trim().toLowerCase();
  return estado.produtos.filter(p=>(!estado.filtro||p.categoriaId===estado.filtro)&&(!b||(p.nome+' '+(p.descricao||'')).toLowerCase().includes(b)));
}
function urlFoto(foto){
  if(!foto)return '';
  return (foto.startsWith('http://')||foto.startsWith('https://'))?foto:'/img/'+encodeURIComponent(foto);
}
function cartao(p){
  const opcoes=p.variacoes.map(v=>`<option value="${v.id}" ${v.estoque<1?'disabled':''}>${esc(v.cor)} · ${esc(v.tamanho)} (${v.estoque>0?v.estoque+' em estoque':'esgotado'})</option>`).join('');
  const temEstoque=p.variacoes.some(v=>v.estoque>0);
  return `<article class="card">
    <div class="foto" title="Clique para ampliar"><img src="${urlFoto(p.foto)}" alt="${esc(p.nome)}" loading="lazy" onerror="this.replaceWith(document.createTextNode('${emoji(p.categoria)}'))"></div>
    <h3>${esc(p.nome)}</h3><p>${esc(p.descricao)}</p>
    <div class="preco">${brl(p.preco)}</div>
    <select aria-label="Variação de ${esc(p.nome)}">${opcoes}</select>
    <button class="primario" data-add ${temEstoque?'':'disabled'}>${temEstoque?'Adicionar ao carrinho':'Esgotado'}</button>
  </article>`;
}
function ligarCartoes(){
  document.querySelectorAll('.card').forEach(el=>{
    const btn=el.querySelector('[data-add]');
    btn.onclick=()=>tentar(async()=>{
      if(!estado.usuario){abrirConta();return;}
      estado.carrinho=await api('carrinho/adicionar',{variacaoId:el.querySelector('select').value,quantidade:1});
      atualizarTopo();aviso('Adicionado ao carrinho.');
    });
    const foto=el.querySelector('.foto');
    foto.onclick=()=>{
      const img=foto.querySelector('img');
      if(img&&img.src)abrirFoto(img.src,img.alt);
    };
  });
}
function listaProdutos(){
  const ps=filtrados();
  return ps.length?`<div class="grade">${ps.map(cartao).join('')}</div>`:'<div class="vazio">Nenhum produto encontrado. Tente outra busca ou categoria.</div>';
}
function lateral(){
  $('#lateral').innerHTML=`<button data-c="" class="${estado.filtro?'':'ativo'}">Todas as categorias</button>`+
    estado.categorias.map(c=>`<button data-c="${c.id}" class="${estado.filtro===c.id?'ativo':''}">${emoji(c.nome)} ${esc(c.nome)}</button>`).join('');
  $('#lateral').querySelectorAll('button').forEach(b=>b.onclick=()=>{estado.filtro=b.dataset.c?Number(b.dataset.c):null;location.hash='#/produtos';rotear();});
}

// ---------- telas ----------
const telas={
  '':()=>`<section class="hero"><div><small>Bem-vindo à OCEANNE E-COMERCE</small><h1>Descubra. Compre. Aproveite.</h1><p>Eletrônicos, acessórios e vestuário com estoque atualizado a cada pedido.</p><a class="primario" href="#/produtos">Ver produtos</a></div><div class="arte" aria-hidden="true">👔👗🎧</div></section>
  <section class="beneficios">
    <div><b>Estoque em tempo real</b><span>Reserva ao finalizar o pedido</span></div>
    <div><b>Carrinho por variação</b><span>Cor e tamanho de cada item</span></div>
    <div><b>Pagamento registrado</b><span>Pedido muda para PAGO</span></div>
    <div><b>Pedidos rastreáveis</b><span>Histórico na sua conta</span></div></section>
  <h2 class="secao">Comprar por categoria</h2>
  <div class="cats">${estado.categorias.map(c=>`<button class="cat" data-cat="${c.id}"><span class="e">${emoji(c.nome)}</span>${esc(c.nome)}</button>`).join('')}</div>
  <h2 class="secao">Produtos <a class="link" href="#/produtos">Ver todos</a></h2>${listaProdutos()}`,
  produtos:()=>`<h2 class="secao">${estado.filtro?esc(estado.categorias.find(c=>c.id===estado.filtro)?.nome):'Todos os produtos'}</h2>${listaProdutos()}`,
  carrinho:()=>{
    if(!estado.usuario)return '<div class="vazio">Entre na sua conta para usar o carrinho.</div>';
    if(estado.usuario.tipo!=='CLIENTE')return '<div class="vazio">O carrinho é exclusivo de clientes.</div>';
    const c=estado.carrinho;
    if(!c.itens.length)return '<h2 class="secao">Carrinho</h2><div class="vazio">Seu carrinho está vazio. <a class="link" href="#/produtos">Ver produtos</a></div>';
    return `<h2 class="secao">Carrinho</h2><table class="tabela"><thead><tr><th>Produto</th><th>Variação</th><th class="num">Preço</th><th class="num">Qtd</th><th class="num">Subtotal</th><th></th></tr></thead><tbody>
    ${c.itens.map(i=>`<tr><td>${esc(i.produto)}</td><td>${esc(i.cor)} · ${esc(i.tamanho)}</td><td class="num">${brl(i.preco)}</td><td class="num">${i.quantidade}</td><td class="num">${brl(i.subtotal)}</td><td><button class="link" data-rem="${i.variacaoId}">Remover</button></td></tr>`).join('')}</tbody></table>
    <div class="total"><span>Total <b>${brl(c.total)}</b></span><button class="primario" id="finalizar">Finalizar pedido</button></div>`;
  },
  pedidos:async()=>{
    if(!estado.usuario)return '<div class="vazio">Entre na sua conta para ver seus pedidos.</div>';
    const ps=await api('pedidos');const func=estado.usuario.tipo==='FUNCIONARIO';
    if(!ps.length)return '<h2 class="secao">Pedidos</h2><div class="vazio">Nenhum pedido ainda.</div>';
    return `<h2 class="secao">${func?'Todos os pedidos':'Meus pedidos'}</h2>`+ps.map(p=>`<article class="pedido"><header><b>Pedido #${p.id}${func?' · '+esc(p.cliente):''}</b><span class="selo ${esc(p.status)}">${esc(p.status)}</span></header>
      <div>${p.itens.map(i=>`${i.quantidade}× ${esc(i.produto)} (${esc(i.cor)}) — ${brl(i.precoUnitario)}`).join('<br>')}</div>
      <div class="total" style="font-size:16px;margin-top:10px"><span>${new Date(p.data).toLocaleString('pt-BR')} · <b>${brl(p.valorTotal)}</b>${p.forma?' · '+esc(p.forma):''}</span>
      ${!func&&p.status==='NOVO'?`<select id="forma${p.id}" aria-label="Forma de pagamento"><option>PIX</option><option>CARTÃO</option><option>BOLETO</option></select><button class="primario" data-pagar="${p.id}">Pagar</button>`:''}</div></article>`).join('');
  },
  painel:async()=>{
    if(!(estado.usuario&&estado.usuario.tipo==='FUNCIONARIO'))return '<div class="vazio">Acesso restrito a funcionários. Entre com <b>admin</b>.</div>';
    const d=await api('painel');
    return `<h2 class="secao">Painel</h2><div class="indicadores"><div class="ind"><span>Faturamento</span><b>${brl(d.faturamento)}</b></div><div class="ind"><span>Pedidos novos</span><b>${d.pedidosNovos}</b></div><div class="ind"><span>Ticket médio</span><b>${brl(d.ticketMedio)}</b></div></div>
    <h2 class="secao">Estoque baixo (5 unidades ou menos)</h2>${d.estoqueBaixo.length?`<table class="tabela"><tbody>${d.estoqueBaixo.map(v=>`<tr><td>${esc(v.produto)}</td><td>${esc(v.cor)}</td><td class="num">${v.estoque} un.</td></tr>`).join('')}</tbody></table>`:'<div class="vazio">Nenhuma variação com estoque baixo.</div>'}`;
  }
};
async function rotear(){
  const rota=(location.hash.replace(/^#\/?/,'')||'');
  const nome=telas[rota]?rota:'';
  document.querySelectorAll('.menu a').forEach(a=>a.classList.toggle('ativo',a.dataset.rota===nome));
  document.querySelector('.layout').classList.toggle('sem-lateral',!['','produtos'].includes(nome));
  lateral();
  $('#tela').innerHTML=await telas[nome]();
  ligar();
}
function ligar(){
  ligarCartoes();
  document.querySelectorAll('[data-cat]').forEach(b=>b.onclick=()=>{estado.filtro=Number(b.dataset.cat);location.hash='#/produtos';});
  document.querySelectorAll('[data-rem]').forEach(b=>b.onclick=()=>tentar(async()=>{estado.carrinho=await api('carrinho/remover',{variacaoId:b.dataset.rem});atualizarTopo();rotear();}));
  const fin=$('#finalizar');
  if(fin)fin.onclick=()=>tentar(async()=>{const r=await api('pedidos/finalizar',{});await carregarCarrinho();aviso('Pedido #'+r.pedidoId+' criado. Falta o pagamento.');location.hash='#/pedidos';});
  document.querySelectorAll('[data-pagar]').forEach(b=>b.onclick=()=>tentar(async()=>{await api('pedidos/pagar',{pedidoId:b.dataset.pagar,forma:$('#forma'+b.dataset.pagar).value});aviso('Pagamento aprovado.');rotear();}));
}
$('#busca').oninput=e=>{estado.busca=e.target.value;if(!['#/','','#/produtos'].includes(location.hash))location.hash='#/produtos';else rotear();};
$('#btnCategorias').onclick=()=>{estado.filtro=null;location.hash='#/produtos';rotear();};
window.addEventListener('hashchange',()=>tentar(rotear));

(async()=>{
  try{
    [estado.produtos,estado.categorias]=await Promise.all([api('produtos'),api('categorias')]);
    estado.usuario=(await api('me')).usuario;
    await carregarCarrinho();await rotear();
  }catch(e){$('#tela').innerHTML='<div class="vazio">Não foi possível carregar a loja: '+esc(e.message)+'</div>';}
})();