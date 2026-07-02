# Known Limitations (v1.0)

1. Local infra validation requires external CLIs not bundled in repository.
2. Full Maven reactor may fail until known core-domain type mismatch is patched.
3. Example workflows are reference implementations and require environment-specific credentials and endpoints.
4. Security scanning effectiveness depends on regularly updated CVE databases in CI runners.
5. Terraform modules provide provider-independent composition contracts and need provider-resource hardening per production environment.
