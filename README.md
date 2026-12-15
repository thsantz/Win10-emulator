# Win10 Emulator for Android

Projeto Android nativo para executar uma máquina virtual Windows 10 em dispositivos ARM64, começando pelo Xiaomi Redmi Pad Pro (8 GB de RAM).

> **Estado atual:** fundação do aplicativo e interface inicial. O mecanismo de virtualização QEMU ainda não está integrado; esta versão não inicia nem instala o Windows.

## Objetivo

- Interface inspirada no Windows 10.
- Configuração de máquinas virtuais.
- Armazenamento de discos virtuais QCOW2.
- Integração planejada com QEMU para Android/ARM64 e emulação x86-64.
- Entrada por toque, teclado e mouse.
- Áudio, rede e compartilhamento de arquivos em etapas posteriores.

## Dispositivo inicial

- Xiaomi Redmi Pad Pro
- 8 GB de RAM
- Android 16
- Plataforma ARM64

## Configuração inicial sugerida

- Memória da VM: 3 GB (ajustável)
- CPUs virtuais: 2 (ajustável)
- Disco virtual: 64 GB, alocação dinâmica planejada

A memória e o disco virtuais serão configuráveis. Um disco QCOW2 dinâmico não precisa ocupar todo o tamanho máximo imediatamente.

## Requisitos e limitações

O Windows x86-64 em um tablet ARM exige emulação de CPU. O desempenho pode ser limitado e dependerá da implementação do QEMU, da configuração da VM e da temperatura do dispositivo. Não há promessa de aceleração gráfica 3D nesta fase.

A imagem ISO e a licença do Windows devem ser fornecidas pelo usuário. O projeto não distribui arquivos do Windows.

## Compilar

Abra o projeto no Android Studio com Android SDK 35 ou superior instalado e sincronize o Gradle. A automação de build será adicionada conforme o projeto evoluir.

## Estrutura

- `app/`: aplicativo Android.
- `app/src/main/java/com/thsantz/win10emulator/`: interface e camada de domínio.
- `VirtualMachineEngine`: contrato inicial para o futuro motor QEMU.

## Licença

A definir.
