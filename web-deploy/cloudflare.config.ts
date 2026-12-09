import { bindings, defineConfig } from "cf/config";
import * as entrypoint from "./worker.ts" with { type: "cf-worker" };

/* Situs Pucupucu Music — Worker terpisah, disajikan di music.pucupucu.web.id. */
export default defineConfig({
  worker: {
    name: "pucupucu-music-site",
    compatibilityDate: "2026-10-01",
    entrypoint,
    domains: ["music.pucupucu.web.id"],
  },
});
