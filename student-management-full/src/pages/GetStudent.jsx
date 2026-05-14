import { useState } from "react";
import api from "../api";

function GetStudent() {

  const [id, setId] = useState("");
  const [student, setStudent] = useState(null);

  const fetchStudent = async () => {
    const res = await api.get(`/${id}/getstudent`);
    setStudent(res.data);
  };

  return (
    <div className="container">

      <h1>Search Student</h1>

      <div
        style={{
          display:"flex",
          flexDirection:"column",
          alignItems:"center",
          justifyContent:"center",
          gap:"15px",
          marginTop:"20px"
        }}
      >

        <input
          type="number"
          placeholder="Enter Student Id"
          value={id}
          onChange={(e)=>setId(e.target.value)}
          style={{width:"300px"}}
        />

        <button
          onClick={fetchStudent}
          style={{width:"320px"}}
        >
          Search
        </button>

      </div>

      {student && (
        <div className="card">
          <h2>{student.name}</h2>
          <p>Email: {student.email}</p>
          <p>Marks: {student.marks}</p>
          <p>Phone: {student.phn}</p>
          <p>Course: {student.course}</p>
        </div>
      )}

    </div>
  );
}

export default GetStudent;