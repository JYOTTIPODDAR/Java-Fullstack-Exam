export default function StatCard({ icon: Icon, label, value, note }) {
  return <div className="stat-card"><span className="stat-icon"><Icon size={19}/></span><small>{label}</small><h2>{value}</h2>{note&&<p>{note}</p>}</div>;
}