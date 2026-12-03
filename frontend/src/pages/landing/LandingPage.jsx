import { Link } from "react-router-dom";
import { ArrowRight, MapPin, ShieldCheck, Clock3, Bike, CheckCircle2, Zap } from "lucide-react";
import Topbar from "../../components/Topbar";

export default function LandingPage() {
  return <div className="landing"><Topbar/>
    <section className="hero wrap"><div className="hero-copy"><div className="kicker"><span/> QUICK CITY RIDES, MADE SIMPLE</div>
      <h1>Book a Bike Taxi<br/>Anytime, <em>Anywhere.</em></h1>
      <p className="hero-text">Fast, affordable and reliable rides around your city. Book a nearby captain and reach your destination without the wait.</p>
      <div className="hero-actions"><Link to="/auth/rider" className="button button-yellow">Book a Ride <ArrowRight size={18}/></Link><Link to="/auth/captain" className="button button-outline">Become a Captain</Link></div>
      <div className="trust-row"><span><ShieldCheck size={17}/> Verified captains</span><span><Clock3 size={17}/> Live ride updates</span></div>
    </div><div className="hero-visual"><div className="visual-orbit orbit-one"/><div className="visual-orbit orbit-two"/>
      <div className="map-card"><div className="map-grid"/><div className="map-road road-one"/><div className="map-road road-two"/><div className="map-route"><span className="route-start"><MapPin size={17}/></span><span className="route-end"><MapPin size={17}/></span></div><div className="map-caption"><i/> Nearby captains <strong>12</strong></div></div>
      <div className="bike-illustration"><div className="bike-circle"><Bike size={126} strokeWidth={1.15}/></div><span className="speed-tag"><Zap size={13}/> ZIP THROUGH TRAFFIC</span></div>
      <div className="floating-note"><CheckCircle2 size={19}/><span><b>Ride confirmed</b><small>Your captain is on the way</small></span></div>
    </div></section>
    <section className="feature-strip wrap" id="services"><div><span className="feature-icon"><MapPin/></span><b>Quick Booking</b><small>Choose pickup and destination</small></div><div><span className="feature-icon"><Bike/></span><b>Live Tracking</b><small>Follow your ride in real time</small></div><div><span className="feature-icon"><ShieldCheck/></span><b>Safe & Verified</b><small>Approved captain network</small></div><div><span className="feature-icon"><Clock3/></span><b>Transparent Fare</b><small>Know your estimate upfront</small></div></section>
    <section className="how-section wrap" id="how"><p className="eyebrow">HOW IT WORKS</p><h2>Three steps. <em>One smooth ride.</em></h2><div className="steps"><article><span>01</span><h3>Set your route</h3><p>Enter pickup and destination to see your estimated fare.</p></article><article><span>02</span><h3>Meet your captain</h3><p>Your request is offered to nearby available captains.</p></article><article><span>03</span><h3>Enjoy the ride</h3><p>Track your journey and start securely with an OTP.</p></article></div></section>
    <section className="cta wrap" id="about"><div><p className="eyebrow">READY TO RIDE?</p><h2>Your next ride is just a tap away.</h2></div><Link className="button button-yellow" to="/auth/rider">Get Started <ArrowRight size={18}/></Link></section>
    <footer className="footer wrap"><span className="brand"><span className="brand-mark"><Bike size={19}/></span>Bike<span className="brand-accent">Taxi</span></span><span>© 2026 BikeTaxi. Academic demo project.</span></footer>
  </div>;
}