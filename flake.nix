{
  inputs = {
    nixpkgs.url = "github:NixOS/nixpkgs/nixos-unstable";
  };

  outputs =
    inputs:
    let
      system = "x86_64-linux";
      pkgs = inputs.nixpkgs.legacyPackages.${system};
    in
    {
      devShells.${system}.default = pkgs.mkShell {
        packages = [
          pkgs.jdk21
          pkgs.maven
          pkgs.netbeans
          pkgs.intellij-idea
        ];

        shellHook = ''
          export JAVA_HOME="${pkgs.jdk21.home}"
        '';
      };
    };
}
