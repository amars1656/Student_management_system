import { Link } from "react-router-dom";

function LandingPage() {

  return (

    <div className="landing-page">

      <div className="glass-card">

        <h1>
          Student Management System
        </h1>

        <p>
          Manage student records with modern React and Spring Boot.
          Add, Search, Delete and View Students Easily.
        </p>

        <div className="landing-buttons">

          <Link to="/add">
            <button>Add Student</button>
          </Link>

          <Link to="/home">
            <button>Get All Students</button>
          </Link>

          <Link to="/get">
            <button>Search Student</button>
          </Link>

          <Link to="/delete">
            <button>Delete Student</button>
          </Link>

        </div>

      </div>

    </div>
  );
}

export default LandingPage;