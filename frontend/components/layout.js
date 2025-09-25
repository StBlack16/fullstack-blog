import Link from 'next/link';

export default function Layout({ children }) {
  return (
    <div className="min-h-screen flex flex-col">
      <nav className="bg-blue-900 text-white p-4 flex gap-5">
        <Link href="/">Home</Link>
        <Link href="/create">Create Post</Link>
      </nav>
      <main className="flex-1 p-6">{children}</main>
      <footer className="bg-gray-100 text-center p-4 text-sm text-gray-600">
        {new Date().getFullYear()} Fullstack Blog
      </footer>
    </div>
  );
}
