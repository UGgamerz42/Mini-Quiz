import React, { useState } from 'react'

export default function Login({ onLogin }) {
  const [username, setUsername] = useState('user')
  const [password, setPassword] = useState('userpass')

  function submit(e) {
    e.preventDefault()
    const token = btoa(`${username}:${password}`)
    onLogin(token)
  }

  return (
    <div className="container" style={{ display: 'grid', placeItems: 'center', minHeight: '100vh' }}>
      <form onSubmit={submit} className="card pad stack" style={{ width: 360 }}>
        <div className="stack" style={{ textAlign: 'center' }}>
          <h2 className="section-title">Welcome back</h2>
          <div className="muted">Sign in to continue to Quiz Portal</div>
        </div>
        <div className="field">
          <label className="label">Username</label>
          <input className="input" value={username} onChange={e => setUsername(e.target.value)} />
        </div>
        <div className="field">
          <label className="label">Password</label>
          <input className="input" type="password" value={password} onChange={e => setPassword(e.target.value)} />
        </div>
        <button className="btn primary" type="submit">Login</button>
      </form>
    </div>
  )
}

