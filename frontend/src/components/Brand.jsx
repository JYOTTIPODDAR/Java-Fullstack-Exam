import { Bike } from "lucide-react";
import { Link } from "react-router-dom";
export default function Brand() {
  return <Link className="brand" to="/"><span className="brand-mark"><Bike size={21}/></span><span>Bike<span className="brand-accent">Taxi</span></span></Link>;
}