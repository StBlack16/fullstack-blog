// frontend/pages/index.js
import Link from 'next/link';
import { useEffect, useState } from 'react';

export default function Home(){
  const [posts, setPosts] = useState([]);
  const load = async () => {
    const res = await fetch('http://localhost:8080/api/posts');
    const data = await res.json();
    setPosts(data);
  };
  useEffect(()=>{ load(); }, []);
  return (
    <div className="container">
      <div className="nav">
        <h2>Demo Blog</h2>
        <div style={{marginLeft:'auto'}}>
          <Link href="/create">Create Post</Link>
        </div>
      </div>

      {posts.length === 0 && <p>No posts yet.</p>}
      {posts.map(p => (
        <div key={p.id} className="post-card">
          <h3><Link href={`/posts/${p.id}`}>{p.title}</Link></h3>
          <div style={{color:'#666', fontSize:13}}>By {p.authorUsername ?? 'Unknown'} • {new Date(p.createdAt).toLocaleString()}</div>
          <p>{p.content?.slice(0, 230)}{p.content && p.content.length>230 && '...'}</p>
        </div>
      ))}
    </div>
  );
}