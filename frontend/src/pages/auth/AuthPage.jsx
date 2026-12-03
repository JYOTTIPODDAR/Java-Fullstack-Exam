import { useState } from "react";
import { Link, useNavigate, useParams } from "react-router-dom";
import { ArrowLeft, Bike, ShieldCheck } from "lucide-react";
import Brand from "../../components/Brand";

export default function AuthPage() {
  const { role = "rider" } = useParams();
  const [mode,setMode] = useState("login");
  const [name,setName] = useState(""); const [email,setEmail] = useState(""); const [password,setPassword] = useState("");
  const navigate = useNavigate(); const captain = role === "captain";
  function submit(e){ e.preventDefault(); navigate(captain?"/captain":"/rider"); }
  return <div className="auth-page"><div className="auth-left"><Brand/><div className="auth-promo"><span className="promo-icon"><Bike size={34}/></span><p className="eyebrow">MOVE WITH BIKETAXI</p><h1>Every journey<br/>starts <em>here.</em></h1><p>Simple booking. Nearby captains. A smoother city ride.</p><div className="auth-trust"><ShieldCheck/> Built around safer, smarter rides</div></div></div>
    <div className="auth-right"><Link to="/" className="back-link"><ArrowLeft size={17}/> Back to home</Link><div className="auth-form-wrap"><p className="eyebrow">{captain?"CAPTAIN PORTAL":"RIDER PORTAL"}</p><h2>{mode==="login"?"Welcome back":"Create your account"}</h2><p className="muted">{mode==="login"?"Enter your details to continue.":"Join BikeTaxi and get moving."}</p>
      <div className="auth-tabs"><button className={mode==="login"?"chosen":""} onClick={()=>setMode("login")}>Login</button><button className={mode==="signup"?"chosen":""} onClick={()=>setMode("signup")}>Create account</button></div>
      <form onSubmit={submit}>{mode==="signup"&&<label>Full name<input required value={name} onChange={e=>setName(e.target.value)} placeholder="Your name"/></label>}<label>Email address<input required type="email" value={email} onChange={e=>setEmail(e.target.value)} placeholder="you@example.com"/></label><label>Password<input required minLength="6" type="password" value={password} onChange={e=>setPassword(e.target.value)} placeholder="At least 6 characters"/></label><button className="button button-yellow full-button" type="submit">{mode==="login"?"Continue":"Create account"}</button></form>
      <p className="demo-note">Demo mode: authentication will be connected to the backend later.</p><div className="role-switch">Are you a {captain?"rider":"captain"}? <Link to={`/auth/${captain?"rider":"captain"}`}>Switch portal</Link></div>
    </div></div></div>;
}