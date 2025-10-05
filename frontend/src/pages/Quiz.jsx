import React, { useEffect, useState } from 'react'

function Timer({ seconds, onExpire }) {
  const [t, setT] = useState(seconds)
  useEffect(() => {
    if (t <= 0) { onExpire(); return }
    const id = setInterval(() => setT(x => x - 1), 1000)
    return () => clearInterval(id)
  }, [t])
  const mm = Math.floor(t / 60)
  const ss = String(t % 60).padStart(2, '0')
  return <div className="timer">Time left: {mm}:{ss}</div>
}

export default function Quiz({ auth }) {
  const [questions, setQuestions] = useState([])
  const [answers, setAnswers] = useState({})
  const [result, setResult] = useState(null)

  useEffect(() => {
    const headers = auth ? { Authorization: `Basic ${auth}` } : {}
    fetch('/api/quiz/10', { headers })
      .then(r => r.json()).then(setQuestions)
  }, [auth])

  function submit() {
    fetch('/api/quiz/evaluate', {
      method: 'POST',
      headers: auth ? { 'Content-Type': 'application/json', Authorization: `Basic ${auth}` } : { 'Content-Type': 'application/json' },
      body: JSON.stringify({ answers })
    }).then(r => r.json()).then(setResult)
  }

  if (result) return (
    <div className="card pad result" style={{ marginTop: 8 }}>
      <h2 className="section-title">Result</h2>
      <div className="muted">Your quiz has been evaluated</div>
      <div className="score">{result.correct} / {result.total}</div>
    </div>
  )

  return (
    <div className="stack-lg">
      <div className="card pad">
        <div className="stack">
          <div className="muted">Timed assessment</div>
          <div style={{ display: 'flex', alignItems: 'center', justifyContent: 'space-between' }}>
            <h2 className="section-title">Quiz</h2>
            <Timer seconds={600} onExpire={submit} />
          </div>
        </div>
      </div>

      {questions.map(q => (
        <div key={q.id} className="card pad stack">
          <div style={{ fontWeight: '600' }}>{q.text}</div>
          <div className="stack">
            {q.options.map(o => (
              <label key={o.id} className="radio-option">
                <input
                  type="radio"
                  name={`q-${q.id}`}
                  checked={answers[q.id] === o.id}
                  onChange={() => setAnswers({ ...answers, [q.id]: o.id })}
                />
                <span>{o.text}</span>
              </label>
            ))}
          </div>
        </div>
      ))}
      <div style={{ display: 'flex', justifyContent: 'flex-end' }}>
        <button className="btn primary" onClick={submit}>Submit</button>
      </div>
    </div>
  )
}

