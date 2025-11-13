// reminders.js
async function loadReminders(){
  const list = document.getElementById('reminderList');
  const pSel = document.getElementById('remPatient');
  if(!list) return;
  try{
    const [patients, reminders] = await Promise.all(['/api/patients','/api/reminders'].map(u=>fetch(u).then(r=>r.json())));
    pSel.innerHTML = patients.map(p=>`<option value="${p.id}">${p.name||p.id}</option>`).join('');
    list.innerHTML = reminders.length ? reminders.map(r=>`<li class="item"><div>${r.message} — ${new Date(r.reminderTime).toLocaleString()}</div><div>${r.completed? '✅':'<button class="small-btn" data-id="'+r.id+'">Mark as Done</button>'}</div></li>`).join('') : '<li class="item">No reminders</li>';
  }catch(e){list.innerHTML='<li class="item">Error loading reminders</li>'; console.error(e)}
}

document.addEventListener('click', async (e)=>{
  if(e.target && e.target.matches('#reminderList .small-btn, .card .small-btn') && e.target.dataset.id){
    const id = e.target.dataset.id;
    const res = await fetch(`/api/reminders/${id}/complete`, { method: 'PUT' });
    if(res.ok) loadReminders();
    else alert('Failed to mark completed');
  }
});

document.addEventListener('submit', async (e)=>{
  if(e.target && e.target.id==='addReminderForm'){
    e.preventDefault();
    const body = {
      message: document.getElementById('remMsg').value,
      reminderTime: document.getElementById('remTime').value,
      patientId: Number(document.getElementById('remPatient').value),
      completed: false
    };
    await fetch('/api/reminders',{method:'POST',headers:{'Content-Type':'application/json'},body:JSON.stringify(body)});
    e.target.reset(); loadReminders();
  }
});

loadReminders();
