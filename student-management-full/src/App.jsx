import { Routes, Route, Link } from "react-router-dom";

import LandingPage from "./pages/LandingPage";
import Home from "./pages/Home";
import AddStudent from "./pages/AddStudent";
import GetStudent from "./pages/GetStudent";
import DeleteStudent from "./pages/DeleteStudent";

function App() {

  return (

    <div>

      <nav className="navbar">

        <Link to="/">Home</Link>

        <Link to="/home">
          Get All
        </Link>

        <Link to="/add">
          Add Student
        </Link>

        <Link to="/get">
          Search Student
        </Link>

        <Link to="/delete">
          Delete Student
        </Link>

      </nav>

      <Routes>

        <Route
          path="/"
          element={<LandingPage />}
        />

        <Route
          path="/home"
          element={<Home />}
        />

        <Route
          path="/add"
          element={<AddStudent />}
        />

        <Route
          path="/get"
          element={<GetStudent />}
        />

        <Route
          path="/delete"
          element={<DeleteStudent />}
        />

      </Routes>

    </div>
  );
}

export default App;