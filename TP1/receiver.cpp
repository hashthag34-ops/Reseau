#include <iostream>
#include <winsock2.h>
#include <ws2tcpip.h>

#pragma comment(lib, "ws2_32.lib")

using namespace std;

int main() {

    WSADATA wsa;

    // Initialisation Winsock
    WSAStartup(MAKEWORD(2,2), &wsa);

    // Création socket UDP
    SOCKET sock =
        socket(AF_INET, SOCK_DGRAM, 0);

    if(sock == INVALID_SOCKET) {
        cout << "Erreur socket" << endl;
        return 1;
    }

    // Autoriser plusieurs receivers
    BOOL reuse = TRUE;

    setsockopt(
        sock,
        SOL_SOCKET,
        SO_REUSEADDR,
        (char*)&reuse,
        sizeof(reuse)
    );

    sockaddr_in addr;

    addr.sin_family = AF_INET;
    addr.sin_port = htons(5000);
    addr.sin_addr.s_addr = INADDR_ANY;

    // Bind
    bind(
        sock,
        (sockaddr*)&addr,
        sizeof(addr)
    );

    // Groupe multicast
    ip_mreq mreq;

    mreq.imr_multiaddr.s_addr =
        inet_addr("230.0.0.1");

    mreq.imr_interface.s_addr =
        INADDR_ANY;

    // Rejoindre groupe
    setsockopt(
        sock,
        IPPROTO_IP,
        IP_ADD_MEMBERSHIP,
        (char*)&mreq,
        sizeof(mreq)
    );

    cout << "Receiver en attente..." << endl;

    char buffer[1024];

    while(true) {

        int len = recv(
            sock,
            buffer,
            sizeof(buffer),
            0
        );

        if(len > 0) {

            buffer[len] = '\0';

            cout << "Message : "
                 << buffer
                 << endl;
        }
    }

    closesocket(sock);

    WSACleanup();

    return 0;
}