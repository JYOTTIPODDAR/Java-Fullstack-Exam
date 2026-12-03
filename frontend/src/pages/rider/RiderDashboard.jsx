import { useState } from "react";
import { MapPin, Navigation, Bike, Clock3, ArrowRight, Wallet, History } from "lucide-react";
import DashboardLayout from "../../components/DashboardLayout";
import StatCard from "../../components/StatCard";
import { Link } from "react-router-dom";

export default function RiderDashboard() {
  const [pickup,setPickup]=useState("GLA University, Mathura"); const [drop,setDrop]=useState("Mathura Railway Station"); const [estimate,setEstimate]=useState(false);
  const fare = Math.max(35,Math.round((pickup.length+drop.length)*2.2+30));
  return <DashboardLayout role="rider" title="Book a Ride" subtitle="Where would you like to go today?">
    <div className="rider-grid"><section className="panel booking-panel"><div className="panel-heading"><div><p className="eyebrow">NEW BOOKING</p><h2>Your next ride</h2></div><span className="round-icon"><Bike/></span></div>
      <label className="location-input"><span className="input-dot green-dot"/><span><small>Pickup location</small><input value={pickup} onChange={e=>{setPickup(e.target.value);setEstimate(false)}}/></span></label><div className="location-connector"/>
      <label className="location-input"><span className="input-dot orange-dot"/><span><small>Destination</small><input value={drop} onChange={e=>{setDrop(e.target.value);setEstimate(false)}} placeholder="Enter destination"/></span></label>
      {estimate&&<div className="fare-result"><div><small>Estimated fare</small><h2>₹{fare}</h2></div><span>Demo estimate · 1.2x surge</span></div>}
      <button className="button button-yellow full-button" disabled={!pickup.trim()||!drop.trim()} onClick={()=>setEstimate(true)}>Estimate Fare <ArrowRight size={18}/></button>
      {estimate&&<Link className="button button-dark full-button" to="/rider/tracking">Continue to tracking</Link>}
      <p className="fine-print">This is a demo estimate. Final fare will be calculated by the backend.</p>
    </section><section className="map-placeholder"><div className="map-pattern"/><div className="map-street street-a">MATHURA ROAD</div><div className="map-street street-b">JANAM BHOOMI</div><div className="map-pin pin-a"><MapPin/></div><div className="map-pin pin-b"><Navigation/></div><div className="map-label"><i/> Map preview</div><div className="map-bottom"><b>Plan your route</b><span>Live map and captain location will connect with backend.</span></div></section></div>
    <div className="stats-grid"><StatCard icon={Bike} label="Total rides" value="08" note="Since joining"/><StatCard icon={Clock3} label="Average pickup" value="4 min" note="Demo metric"/><StatCard icon={Wallet} label="Wallet balance" value="₹240" note="Sample balance"/></div>
    <div className="section-row"><h2>Quick access</h2><Link to="/history">View ride history <ArrowRight size={15}/></Link></div>
  </DashboardLayout>;
}