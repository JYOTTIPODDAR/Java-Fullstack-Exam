import { useState } from "react";
import { Bike, IndianRupee, Clock3, MapPin, Check, X, ArrowRight } from "lucide-react";
import { Link } from "react-router-dom";
import DashboardLayout from "../../components/DashboardLayout";
import StatCard from "../../components/StatCard";

export default function CaptainDashboard(){
  const [online,setOnline]=useState(true); const [requests,setRequests]=useState([{id:1,from:"GLA University, Mathura",to:"Mathura Railway Station",distance:"5.2 km",fare:"₹78",time:"2 min away"},{id:2,from:"Mathura Junction",to:"Krishna Nagar",distance:"3.8 km",fare:"₹65",time:"4 min away"}]);
  return <DashboardLayout role="captain" title="Captain Dashboard" subtitle="Manage your availability and incoming ride requests.">
    <div className="captain-banner"><div><p className="eyebrow">YOUR AVAILABILITY</p><h2>{online?"You're online and ready":"You're currently offline"}</h2><p>{online?"You can receive nearby ride requests.":"Go online when you're ready to ride."}</p></div><button className={`toggle-button ${online?"toggle-on":""}`} onClick={()=>setOnline(!online)}><span/>{online?"Online":"Offline"}</button></div>
    <div className="stats-grid"><StatCard icon={IndianRupee} label="Today's earnings" value="₹650" note="+12% this week"/><StatCard icon={Bike} label="Rides completed" value="06" note="Today"/><StatCard icon={Clock3} label="Online time" value="4h 20m" note="Today"/></div>
    <div className="section-row"><h2>New ride requests <span className="count-badge">{requests.length}</span></h2><span className="muted">Offers expire soon</span></div>
    {online?requests.map(r=><div className="request-card" key={r.id}><div className="request-route"><div><span className="input-dot green-dot"/><span><small>Pickup</small><b>{r.from}</b></span></div><div><span className="input-dot orange-dot"/><span><small>Drop</small><b>{r.to}</b></span></div></div><div className="request-meta"><b className="fare-text">{r.fare}</b><span>{r.distance}</span><span>{r.time}</span></div><div className="request-actions"><button className="button button-reject" onClick={()=>setRequests(old=>old.filter(x=>x.id!==r.id))}><X size={16}/> Reject</button><Link className="button button-yellow" to="/captain/otp"><Check size={16}/> Accept</Link></div></div>):<div className="empty-state">You are offline. Turn on availability to receive ride requests.</div>}
  </DashboardLayout>;
}