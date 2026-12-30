ServerManager manager = new ServerManager(this);

// अपना अधिकृत सर्वर जोड़ें
manager.addServer(
    "My Private Server",
    "YOUR_SERVER_HOST",
    443
);

// सर्वर की सूची प्राप्त करें
manager.getServers();
