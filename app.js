const byId=id=>document.getElementById(id);
const input=byId('sample');
function render(){
 const v=evaluateSample(input.value),ready=!input.value;
 byId('rating').textContent=ready?'Ready to test':v.rating;
 byId('reason').textContent=ready?'Enter a sample or choose an example to see its rating.':v.reason;
 byId('len').textContent=v.length+' characters';
 byId('pattern').textContent=ready?'Awaiting sample':v.rating==='Invalid'?'Blank input':v.listed?'Blocklist match':v.unit?'Repeated block':'No rule match for patterns';
 document.querySelectorAll('.meter i').forEach((el,i)=>el.classList.toggle('on',i<({Weak:1,Medium:2,Strong:3}[v.rating]||0)));
}
input.addEventListener('input',render);
function visibility(show){input.type=show?'text':'password';byId('show').textContent=show?'Hide':'Show';byId('show').setAttribute('aria-pressed',String(show));}
byId('show').onclick=()=>visibility(input.type==='password');
byId('clear').onclick=()=>{input.value='';visibility(false);render();input.focus()};
document.querySelectorAll('[data-sample]').forEach(b=>b.onclick=()=>{input.value=b.dataset.sample;visibility(true);render()});
document.querySelectorAll('[data-page]').forEach(b=>b.onclick=()=>{document.querySelectorAll('main>section').forEach(s=>s.hidden=s.id!==b.dataset.page);document.querySelectorAll('[data-page]').forEach(n=>n.removeAttribute('aria-current'));b.setAttribute('aria-current','page')});
function runTests(){let count=0;const rows=byId('rows');rows.replaceChildren();for(const [name,value,expected] of cases){const actual=evaluateSample(value).rating, pass=actual===expected;if(pass)count++;const row=rows.insertRow();for(const text of [name,expected,actual,pass?'Pass':'Fail'])row.insertCell().textContent=text;row.lastChild.className=pass?'pass':''}byId('summary').textContent=count+' of '+cases.length+' test cases passed.'}
byId('run').onclick=runTests;runTests();
