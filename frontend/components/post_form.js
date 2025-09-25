import { useState } from 'react';
export default function PostForm({ initial = { title: '', content: '' }, onSubmit }) {
  const [title, setTitle] = useState(initial.title);
  const [content, setContent] = useState(initial.content);
  return (
    <form
      onSubmit={(e) => {
        e.preventDefault();
        onSubmit({ title, content });
      }}
    >
      <div className="form-row">
        <label>Title</label>
        <input
          className="input"
          value={title}
          onChange={(e) => setTitle(e.target.value)}
          required
        />
      </div>
      <div className="form-row">
        <label>Content</label>
        <textarea
          className="input"
          value={content}
          onChange={(e) => setContent(e.target.value)}
          required
        />
      </div>
      <div className="actions">
        <button type="submit">Save</button>
      </div>
    </form>
  );
}
