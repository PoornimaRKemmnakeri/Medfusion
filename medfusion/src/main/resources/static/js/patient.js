// patients.js
async function loadPatients(){
  const ul = document.getElementById('patientList');
  if(!ul) return;
  try{
    const res = await fetch('/api/patients');
    const data = await res.json();
    ul.innerHTML = data.length ? data.map(p=>`<li class="item"><div>${p.name}</div><div>${p.age||''} yrs</div></li>`).join('') : '<li class="item">No patients</li>';
  }catch(e){ul.innerHTML='<li class="item">Error</li>'; console.error(e)}
}
document.addEventListener('submit', async (e)=>{
  if(e.target && e.target.id==='addPatientForm'){
    e.preventDefault();
    const body = { name: document.getElementById('pName').value, age: parseInt(document.getElementById('pAge').value||0), gender: document.getElementById('pGender').value };
    await fetch('/api/patients',{method:'POST',headers:{'Content-Type':'application/json'},body:JSON.stringify(body)});
    e.target.reset(); loadPatients();
  }
});
loadPatients();
