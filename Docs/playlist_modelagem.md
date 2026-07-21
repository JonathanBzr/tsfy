Considerações sobre manipulação de Playlists

- Uso de vetores puros (arrays): a implementação de `Playlist` foi adaptada para usar um vetor `Musica[]` com gerenciamento manual de capacidade. Isso atende ao pedido de "vetores puros" e evita dependência direta em coleções dinâmicas da API.
- Crescimento: o vetor é expandido em blocos (tamanho inicial 10) quando necessário. Essa estratégia é simples e eficiente para o escopo do projeto.
- API da `Playlist`: adicionados métodos para `adicionarMusica`, `removerMusica`, `buscarPorTitulo`, `listarMusicas` e `getQuantidade`.
- Compatibilidade: o getter `getMusicas()` mantém compatibilidade retornando um `ArrayList<Musica>` (conversão interna) para minimizar quebras no código existente.
- Autenticação e autorização: as operações que modificam uma playlist devem ser feitas apenas pelo dono da playlist. O `PlaylistControlador` valida que o `Usuario` autenticado coincide com o dono (comparação por CPF) antes de permitir alterações.
- Observações de modelagem: usar vetores puros exige cuidado ao serializar/iterar; considere encapsular lógica de iteração no próprio domínio (já implementado em `listarMusicas`).

Recomendações futuras

- Implementar equals/hashCode em `Usuario` e `Musica` para comparar instâncias de forma segura.
- Inicializar a lista/vetor de playlists dentro de `Usuario` (se desejar refletir propriedade bi-direcional), hoje a gestão fica centralizada em `PlaylistControlador`.
- Adicionar testes unitários para validar redimensionamento e operações concorrentes (se aplicável).
