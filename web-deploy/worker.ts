// Aset statik dilayani lebih dulu oleh platform; worker hanya menangkap sisanya.
export default { async fetch() { return new Response("Not found", { status: 404 }); } };
