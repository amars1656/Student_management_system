
import { useEffect, useState } from "react";
import api from "../api";

function Home() {
  const [students, setStudents] = useState([]);

  const loadStudents = async () => {
    const res = await api.get("/getAll");
    setStudents(res.data);
  };

  useEffect(() => {
    loadStudents();
  }, []);

  return (
    <div className="container">
      <h1>All Students</h1>

      <table>
        <thead>
          <tr>
            <th>Id</th>
            <th>Name</th>
            <th>Email</th>
            <th>Marks</th>
            <th>Phone</th>
            <th>Course</th>
          </tr>
        </thead>

        <tbody>
          {students.map((s, i) => (
            <tr key={i}>
              <td>{s.id}</td>
              <td>{s.name}</td>
              <td>{s.email}</td>
              <td>{s.marks}</td>
              <td>{s.phn}</td>
               <td>{s.course}</td>
            </tr>
          ))}
        </tbody>
      </table>
    </div>
  );
}

export default Home;
