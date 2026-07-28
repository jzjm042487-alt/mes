
import { Injector, StaticProvider, HttpClient  } from '@farris/mobile-devkit';
import { DispatchOrderDetailProxy } from './model.proxy';
import { ModelRepository } from "./model.repository";

const ModelProviders: StaticProvider[] = [
        { provide: DispatchOrderDetailProxy, useClass: DispatchOrderDetailProxy, deps: [HttpClient] },
        { provide: ModelRepository, useClass: ModelRepository, deps: [Injector] }
]
export { ModelProviders };