
import { Injector, StaticProvider, HttpClient  } from '@farris/mobile-devkit';
import { DispatchOrderProxy } from './model.proxy';
import { ModelRepository } from "./model.repository";

const ModelProviders: StaticProvider[] = [
        { provide: DispatchOrderProxy, useClass: DispatchOrderProxy, deps: [HttpClient] },
        { provide: ModelRepository, useClass: ModelRepository, deps: [Injector] }
]
export { ModelProviders };