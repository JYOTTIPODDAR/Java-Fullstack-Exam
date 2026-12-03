import { Link } from "react-router-dom";
import Brand from "./Brand";
export default function Topbar() {
  return <header className="topbar"><Brand/><nav className="top-links"><a href="#services">Services</a><a href="#how">How it works</a><a href="#about">About</a></nav><Link className="button button-yellow button-small" to="/auth/rider">Get Started</Link></header>;
}