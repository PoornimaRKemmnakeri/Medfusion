// appointments.js
async function loadAppointments(){
  const list = document.getElementById('appointmentList');
  const pSel = document.getElementById('apptPatient');
  const dSel = document.getElementById('apptDoctor');
  if(!list) return;
  try{
    const [patients, doctors, appts] = await Promise.all(['/api/patients','/api/doctors','/api/appointments'].map(u=>fetch(u).then(r=>r.json())));
    pSel.innerHTML = patients.map(p=>`<option value="${p.id}">${p.name||p.id}</option>`).join('');
    dSel.innerHTML = doctors.map(d=>`<option value="${d.id}">${d.name||d.id}</option>`).join('');
    list.innerHTML = appts.length ? appts.map(a=>{
      const doc = doctors.find(d=>d.id===a.doctorId); const pat = patients.find(p=>p.id===a.patientId);
      const date = a.appointmentDate ? new Date(a.appointmentDate).toLocaleString() : a.appointmentDate;
      return `<li class="item"><div>${pat?pat.name:'Patient #'+a.patientId} → ${doc?doc.name:'Doctor #'+a.doctorId}</div><div>${date} [${a.status}]</div></li>`;
    }).join('') : '<li class="item">No appointments</li>';
  }catch(e){list.innerHTML='<li class="item">Error</li>'; console.error(e)}
}

document.addEventListener('submit', async (e)=>{
  if(e.target && e.target.id==='addAppointmentForm'){
    e.preventDefault();
    const payload = {
      patientId: Number(document.getElementById('apptPatient').value),
      doctorId: Number(document.getElementById('apptDoctor').value),
      appointmentDate: document.getElementById('apptDate').value,
      status: 'SCHEDULED'
    };
    await fetch('/api/appointments',{method:'POST',headers:{'Content-Type':'application/json'},body:JSON.stringify(payload)});
    e.target.reset(); loadAppointments();
  }
});
loadAppointments();
