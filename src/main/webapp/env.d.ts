/// <reference types="vite/client" />
declare const __APP_INFO__: {
  pkg: {
    name: string;
    version: string;
    // ggf. weitere Felder aus package.json, die du brauchst
  };
  lastBuildTime: string;
};

declare const __APP_VERSION__: {
  version: string | undefined;
};
