import React, { useState } from 'react'
import Login from './Login'
import Quiz from './Quiz'
import Admin from './Admin'

export default function App() {
  const [auth, setAuth] = useState(null) // base64 basic auth
  const [view, setView] = useState('quiz')

  // Allow taking quiz without login; admin still needs auth

  return (
    <div>
      <div className="app-header">
        <div className="container app-header-inner">
          <div className="brand">Quiz Portal</div>
          <a className={`nav ${view==='quiz'?'active':''}`} onClick={() => setView('quiz')}>Quiz</a>
          <a className={`nav ${view==='admin'?'active':''}`} onClick={() => setView('admin')}>Admin</a>
          <div className="spacer" />
          {auth ? (
            <button className="btn" onClick={() => setAuth(null)}>Logout</button>
          ) : (
            <a className="nav" onClick={() => setView('login')}>Login</a>
          )}
        </div>
      </div>
      <main className="container stack-lg">
        {view === 'quiz' && <Quiz auth={auth} />}
        {view === 'admin' && (auth ? <Admin auth={auth} /> : <Login onLogin={setAuth} />)}
        {view === 'login' && <Login onLogin={setAuth} />}
        <div className="footer">Built with React + Vite</div>
      </main>
    </div>
  )
}

