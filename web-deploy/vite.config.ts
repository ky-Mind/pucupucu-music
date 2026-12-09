import { defineConfig } from "vite";
import { cloudflare } from "@cloudflare/vite-plugin";

// Situs statik Pucupucu Music (folder ../site) disajikan apa adanya di root domain.
export default defineConfig({ publicDir: "../site", plugins: [cloudflare()] });
