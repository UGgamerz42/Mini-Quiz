import React, { useEffect, useState } from 'react'

export default function Admin({ auth }) {
  const [questions, setQuestions] = useState([])
  const [text, setText] = useState('')
  const [opts, setOpts] = useState(['', '', '', ''])
  const [correctIndex, setCorrectIndex] = useState(0)

  function load() {
    fetch('/api/quiz/50', { headers: { Authorization: `Basic ${auth}` } })
      .then(r => r.json()).then(setQuestions)
  }

  useEffect(() => { load() }, [auth])

  function save() {
    const payload = {
      text,
      topic: 'General',
      difficulty: 'EASY',
      options: opts.map((t, i) => ({ text: t, correct: i === correctIndex }))
    }
    fetch('/api/admin/questions', {
      method: 'POST',
      headers: { 'Content-Type': 'application/json', Authorization: `Basic ${auth}` },
      body: JSON.stringify(payload)
    }).then(r => {
      if (!r.ok) throw new Error('Failed to save')
      return r.json()
    }).then(() => { setText(''); setOpts(['','','','']); setCorrectIndex(0); load() })
      .catch(e => alert(e.message))
  }

  return (
    <div className="stack-lg">
      <div className="card pad stack">
        <div className="stack">
          <h2 className="section-title">Admin Question Bank</h2>
          <div className="muted">Create and manage quiz questions</div>
        </div>

        <div className="stack">
          <div className="field">
            <label className="label">Question</label>
            <input className="input" value={text} onChange={e => setText(e.target.value)} />
          </div>
          <div className="grid-2">
            {opts.map((v, i) => (
              <div key={i} className="field">
                <label className="label">Option {i + 1}</label>
                <input className="input" value={v} onChange={e => setOpts(opts.map((x, idx) => idx === i ? e.target.value : x))} />
                <label className="radio-option" style={{ width: 'fit-content' }}>
                  <input type="radio" checked={i === correctIndex} onChange={() => setCorrectIndex(i)} /> Correct answer
                </label>
              </div>
            ))}
          </div>
          <div style={{ display: 'flex', justifyContent: 'flex-end' }}>
            <button className="btn primary" onClick={save}>Save question</button>
          </div>
        </div>
      </div>

      <div className="card pad stack">
        <h3 className="section-title">Existing Questions</h3>
        <div className="list">
          {questions.map(q => (
            <div key={q.id} className="list-item">
              <div style={{ fontWeight: 600 }}>{q.text}</div>
              <ul style={{ margin: '8px 0 0 18px' }}>
                {q.options.map(o => <li key={o.id}>{o.text}</li>)}
              </ul>
            </div>
          ))}
        </div>
      </div>
    </div>
  )
}

