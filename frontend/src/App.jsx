import { Routes, Route } from "react-router-dom";
import LandingPage from "./pages/landing/LandingPage";
import AuthPage from "./pages/auth/AuthPage";
import RiderDashboard from "./pages/rider/RiderDashboard";
import CaptainDashboard from "./pages/captain/CaptainDashboard";
import AdminDashboard from "./pages/admin/AdminDashboard";
import HistoryPage from "./pages/history/HistoryPage";
import EarningsPage from "./pages/earnings/EarningsPage";
import TrackingPage from "./pages/rider/TrackingPage";
import OtpPage from "./pages/captain/OtpPage";
import NotFound from "./pages/NotFound";

export default function App() {
  return <Routes>
    <Route path="/" element={<LandingPage />} />
    <Route path="/auth/:role" element={<AuthPage />} />
    <Route path="/rider" element={<RiderDashboard />} />
    <Route path="/rider/tracking" element={<TrackingPage />} />
    <Route path="/captain" element={<CaptainDashboard />} />
    <Route path="/captain/otp" element={<OtpPage />} />
    <Route path="/admin" element={<AdminDashboard />} />
    <Route path="/history" element={<HistoryPage />} />
    <Route path="/earnings" element={<EarningsPage />} />
    <Route path="*" element={<NotFound />} />
  </Routes>;
}