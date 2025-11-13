// doctors.js
async function loadDoctors(){
  const ul = document.getElementById('doctorList');
  if(!ul) return;
  try{
    const res = await fetch('/api/doctors');
    const data = await res.json();
    ul.innerHTML = data.length ? data.map(d=>`<li class="item"><div><b>${d.name}</b> — ${d.specialization||''}</div><div>${d.availability||''}</div></li>`).join('') : '<li class="item">No doctors</li>';
  }catch(e){ ul.innerHTML = '<li class="item">Error loading</li>'; console.error(e);}
}
document.addEventListener('submit', async (e)=>{
  if(e.target && e.target.id==='addDoctorForm'){
    e.preventDefault();
    const body = { name: document.getElementById('dName').value, specialization: document.getElementById('dSpec').value, availability: document.getElementById('dAvail').value };
    await fetch('/api/doctors',{ method:'POST', headers:{'Content-Type':'application/json'}, body: JSON.stringify(body) });
    e.target.reset(); loadDoctors();
  }
});
loadDoctors();
