#include <stdio.h>
#include <time.h>
#include <locale.h>


int main() {
    setlocale(LC_ALL, "");
    struct tm data_inicial = {0}; // Inicializa todos os membros com 0
    data_inicial.tm_year = 2024 - 1900; // Ano inicial (ajustado para a época Unix)
    data_inicial.tm_mon = 9; // Mês inicial (0-11)
    data_inicial.tm_mday = 19; // Dia inicial

    time_t timestamp_inicial = mktime(&data_inicial);

    while (1) {
        time_t timestamp_atual = time(NULL);
        double diff = difftime(timestamp_atual, timestamp_inicial);
        int dias = diff / (60 * 60 * 24);

        printf("Já se passaram %d dias desde 19 de outubro de 2024.\n", dias);

        //Ajuste o intervalo de tempo aqui (em segundos)
        sleep(1); //Pausa por 1 segundo
    }

    return 0;
}