import { useRouter } from 'next/router';
import { useEffect, useState } from 'react';
import PostForm from '../../components/post_form';
import Link from 'next/link';

export default function Edit() {
  const router = useRouter();
  const { id } = router.query;
  const [initial, setInitial] = useState(null);

  useEffect(() => {
    if (!id) return;
    fetch(`http://localhost:8080/api/posts/${id}`)
      .then((r) => r.json())
      .then((d) => setInitial({ title: d.title, content: d.content }));
  }, [id]);

  const handle = async (data) => {
    await fetch(`http://localhost:8080/api/posts/${id}`, {
      method: 'PUT',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify({ ...data }),
    });
    router.push(`/posts/${id}`);
  };

  if (!initial) return <div className="container">Please wait Patienctly as the page loads…</div>;
  return (
    <div className="container">
      <div className="nav">
        <Link href={`/posts/${id}`}>← Back</Link>
        <h3 style={{ marginLeft: 12 }}>Edit Post</h3>
      </div>
      <PostForm initial={initial} onSubmit={handle} />
    </div>
  );
}
