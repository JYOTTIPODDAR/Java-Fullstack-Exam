import { NavLink, Link } from "react-router-dom";
import { LayoutDashboard, History, Wallet, MapPin, LogOut, Users, Bike } from "lucide-react";
import Brand from "./Brand";

export default function DashboardLayout({ role, title, subtitle, children }) {
  const items = role === "captain"
    ? [{to:"/captain",label:"Dashboard",icon:LayoutDashboard},{to:"/earnings",label:"My Earnings",icon:Wallet},{to:"/history",label:"Ride History",icon:History}]
    : role === "admin"
    ? [{to:"/admin",label:"Dashboard",icon:LayoutDashboard},{to:"/history",label:"Rides",icon:History}]
    : [{to:"/rider",label:"Book Ride",icon:MapPin},{to:"/rider/tracking",label:"Live Tracking",icon:Bike},{to:"/history",label:"My Rides",icon:History}];
  return <div className="dashboard-shell">
    <aside className="sidebar"><Brand/><div className="side-label">{role} workspace</div>
      {items.map(({to,label,icon:Icon})=><NavLink end key={to} to={to} className={({isActive})=>`side-link ${isActive?"selected":""}`}><Icon size={18}/>{label}</NavLink>)}
      {role==="admin"&&<div className="side-link"><Users size={18}/>Captain Approval</div>}
      <div className="sidebar-bottom"><Link to="/" className="side-link"><LogOut size={18}/>Back to website</Link></div>
    </aside>
    <main className="dashboard-main"><div className="dash-top"><span className="mobile-brand"><Brand/></span><span className="online-pill"><i/> Demo workspace</span></div>
      <div className="page-heading"><div><p className="eyebrow">{role} portal</p><h1>{title}</h1><p className="muted">{subtitle}</p></div><div className="avatar">{role[0].toUpperCase()}</div></div>
      {children}
    </main>
  </div>;
}