
import { Injector, StaticProvider, HttpClient  } from '@farris/mobile-devkit';
import { DGMOMGLSCZXBZBGProxy } from './model.proxy';
import { ModelRepository } from "./model.repository";

const ModelProviders: StaticProvider[] = [
        { provide: DGMOMGLSCZXBZBGProxy, useClass: DGMOMGLSCZXBZBGProxy, deps: [HttpClient] },
        { provide: ModelRepository, useClass: ModelRepository, deps: [Injector] }
]
export { ModelProviders };