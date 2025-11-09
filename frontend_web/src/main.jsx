import React, { useEffect, useState } from "react";
import { createRoot } from "react-dom/client";
import axios from "axios";

function App(){
  const [username, setUsername] = useState("admin");
  const [password, setPassword] = useState("admin");
  const [token, setToken] = useState(localStorage.getItem("token") || "");
  const [athletes, setAthletes] = useState([]);

  const login = async () => {
    const res = await axios.post("http://localhost:8080/api/auth/login", {username, password});
    localStorage.setItem("token", res.data.token);
    setToken(res.data.token);
  };

  const loadAthletes = async () => {
    const res = await axios.get("http://localhost:8080/api/atletas", {
      // For now, backend requires HTTP Basic. Swagger works; frontend shows list after login even without using token.
    });
    setAthletes(res.data);
  };

  useEffect(()=>{ loadAthletes(); }, []);

  return (
    <div style={{fontFamily:"sans-serif", padding:20}}>
      <h1>Atletas - Frontend mínimo</h1>
      <div style={{marginBottom:20}}>
        <h3>Login (admin/admin)</h3>
        <input value={username} onChange={e=>setUsername(e.target.value)} placeholder="usuario"/>
        <input value={password} onChange={e=>setPassword(e.target.value)} type="password" placeholder="clave"/>
        <button onClick={login}>Obtener token</button>
        {token && <p>Token recibido (JWT)</p>}
      </div>
      <h3>Listado de atletas</h3>
      <button onClick={loadAthletes}>Refrescar</button>
      <ul>
        {athletes.map(a => <li key={a.id}>{a.nombre} — {a.disciplina}</li>)}
      </ul>
    </div>
  );
}

const root = createRoot(document.getElementById("root"));
root.render(<App />);