# GameVault · PR2 · El DAO de ressenyes

Nom i cognoms: ______________________

## Com s'executa

1. Tingues MariaDB en marxa amb la base de dades `gamevault_proves`.
   Si l'has tocat, torna a executar `sql/01_gamevault_proves.sql` i
   `sql/03_procediments_gamevault.sql` (amb DBeaver o amb la consola).
2. Obre el projecte amb IntelliJ (és un projecte Maven).
3. Executa `cat.pratfp.gamevault.ressenyes.ProvaRessenyes`.

## FORAT 10 · Preguntes (respon amb 2-4 línies cadascuna)

**1. Connectors (CA 2.1).** Digues un avantatge i un inconvenient de
fer servir un connector JDBC com el de MariaDB.

Un connector JDBC permet que Java es comuniqui amb MariaDB i faci consultes.
Un desavantatge és que cal instal·lar i configurar el connector adequat.

**2. Encastat o independent (CA 2.2).** MariaDB és un gestor
independent i SQLite és encastat. Quina diferència hi ha? Per a què
faries servir cadascun a GameVault?

MariaDB funciona com un servidor separat i permet compartir dades entre diversos usuaris.
SQLite desa les dades en un fitxer i és útil per a una versió senzilla i local de GameVault.

**3. L'estructura de la taula (CA 2.5).** Mira el `CREATE TABLE
ressenya` de `sql/01_gamevault_proves.sql`. Quina restricció impedeix
que un jugador escrigui dues ressenyes del mateix joc? I quina fa
fallar la ressenya «dolenta» de l'apartat C?

La restricció `UNIQUE (joc_id, jugador_id)` impedeix que un jugador escrigui dues ressenyes del mateix joc.
La clau forana `fk_res_jugador` fa fallar la ressenya de l'apartat C perquè el jugador 99 no existeix.

## Declaració d'ús d'IA

Si has fet servir alguna eina d'IA, digues quina i per a què.

He fet servir Claude per revisar la teoria, Codex per rebre ajuda amb el codi i Qwen per traduir documents.
