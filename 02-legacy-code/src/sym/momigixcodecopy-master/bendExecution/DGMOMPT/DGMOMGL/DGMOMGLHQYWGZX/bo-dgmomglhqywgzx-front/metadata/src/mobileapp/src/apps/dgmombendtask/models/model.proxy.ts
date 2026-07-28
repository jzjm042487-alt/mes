
import { HttpClient } from '@farris/mobile-devkit';
import { BefProxy} from '@farris/mobile-bef';
import { switchMap, map, catchError } from 'rxjs/operators';

export class DispatchOrderProxy extends BefProxy {

    public baseUrl = '/api/dgmompt/dgmomgl/v1.0/dgmombendtask_mfrm';

    constructor(
        httpClient: HttpClient) {
        super(httpClient);
    }
}