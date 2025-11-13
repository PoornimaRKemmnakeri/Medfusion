// medicines.js
async function loadMedicines(){
  const ul = document.getElementById('medicineList');
  if(!ul) return;
  try{
    const res = await fetch('/api/medicines');
    const data = await res.json();
    ul.innerHTML = data.length ? data.map(m=>`<li class="item"><div>${m.name}</div><div>${m.description||m.dosage||''}</div></li>`).join('') : '<li class="item">No medicines</li>';
  }catch(e){ul.innerHTML='<li class="item">Error</li>'; console.error(e)}
}
document.addEventListener('submit', async (e)=>{
  if(e.target && e.target.id==='addMedicineForm'){
    e.preventDefault();
    const body = { name: document.getElementById('mName').value, description: document.getElementById('mDesc').value, dosage: document.getElementById('mDosage').value };
    await fetch('/api/medicines',{method:'POST',headers:{'Content-Type':'application/json'},body:JSON.stringify(body)});
    e.target.reset(); loadMedicines();
  }
});
loadMedicines();
