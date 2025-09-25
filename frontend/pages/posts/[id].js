import { useRouter } from 'next/router';
import { useEffect, useState } from 'react';
import Link from 'next/link';

export default function PostDetail() {
  const router = useRouter();
  const { id } = router.query;
  const [post, setPost] = useState(null);
  const [comment, setComment] = useState('');

  const load = async () => {
    if (!id) return;
    const res = await fetch(`http://localhost:8080/api/posts/${id}`);
    const data = await res.json();
    setPost(data);
  };

  useEffect(() => {
    load();
  }, [id]);

  const handleDelete = async () => {
    if (!confirm('Delete this post?')) return;
    await fetch(`http://localhost:8080/api/posts/${id}`, { method: 'DELETE' });
    router.push('/');
  };

  const addComment = async () => {
    if (!comment.trim()) return;
    await fetch('http://localhost:8080/api/comments', {
      method: 'POST',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify({ content: comment, postId: parseInt(id) }),
    });
    setComment('');
    load();
  };

  if (!post) return <div className="container">Loading…</div>;

  return (
    <div className="container">
      <div className="nav">
        <Link href="/">← Back</Link>
        <div style={{ marginLeft: 'auto' }}>
          <Link href={`/edit/${post.id}`}>Edit</Link>{' '}
          <a style={{ marginLeft: 8 }} onClick={handleDelete}>
            Delete
          </a>
        </div>
      </div>

      <h2>{post.title}</h2>
      <div style={{ color: '#666', fontSize: 13 }}>
        By {post.authorUsername ?? 'Unknown'} • {new Date(post.createdAt).toLocaleString()}
      </div>
      <div style={{ whiteSpace: 'pre-wrap', marginTop: 12 }}>{post.content}</div>

      <hr />
      <h4>Comments</h4>
      {post.comments && post.comments.length === 0 && <p>No comments</p>}
      {post.comments &&
        post.comments.map((c) => (
          <div key={c.id} style={{ borderTop: '1px solid #eee', padding: '8px 0' }}>
            <div style={{ fontSize: 13, color: '#444' }}>
              {c.authorUsername ?? 'Anon'} • {new Date(c.createdAt).toLocaleString()}
            </div>
            <div style={{ whiteSpace: 'pre-wrap' }}>{c.content}</div>
          </div>
        ))}

      <div style={{ marginTop: 12 }}>
        <textarea
          className="input"
          value={comment}
          onChange={(e) => setComment(e.target.value)}
          placeholder="Add a comment"
        />
        <div className="actions">
          <button onClick={addComment}>Post comment</button>
        </div>
      </div>
    </div>
  );
}
