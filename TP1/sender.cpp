#include <iostream>
#include <winsock2.h>
#include <ws2tcpip.h>

#pragma comment(lib, "ws2_32.lib")

using namespace std;

int main() {

    WSADATA wsa;

    WSAStartup(MAKEWORD(2,2), &wsa);

    SOCKET sock =
        socket(AF_INET, SOCK_DGRAM, 0);

    if(sock == INVALID_SOCKET) {

        cout << "Erreur socket" << endl;

        return 1;
    }

    sockaddr_in addr;

    addr.sin_family = AF_INET;
    addr.sin_port = htons(5000);

    addr.sin_addr.s_addr =
        inet_addr("230.0.0.1");

    string msg;

    cout << "Tape un message :" << endl;

    while(true) {

        getline(cin, msg);

        sendto(
            sock,
            msg.c_str(),
            msg.size(),
            0,
            (sockaddr*)&addr,
            sizeof(addr)
        );
    }

    closesocket(sock);

    WSACleanup();

    return 0;
}