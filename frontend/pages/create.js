import PostForm from '../components/post_form';
import { useRouter } from 'next/router';

export default function Create() {
  const router = useRouter();
  const handle = async (data) => {
    await fetch('http://localhost:8080/api/posts', {
      method: 'POST',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify({ ...data }),
    });
    router.push('/');
  };
  return (
    <div className="container">
      <div className="nav">
        <a href="/">← Back</a>
        <h3 style={{ marginLeft: 12 }}>Create Post</h3>
      </div>
      <PostForm onSubmit={handle} />
    </div>
  );
}
