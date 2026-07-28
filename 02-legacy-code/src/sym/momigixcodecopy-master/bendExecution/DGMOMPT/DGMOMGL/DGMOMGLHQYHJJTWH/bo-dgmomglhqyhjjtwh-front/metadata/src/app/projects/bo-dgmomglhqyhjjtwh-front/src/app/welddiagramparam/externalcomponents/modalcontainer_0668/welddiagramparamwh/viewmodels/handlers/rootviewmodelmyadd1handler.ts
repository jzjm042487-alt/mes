
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { WeldDiagramParamWHFrmControllerService as WeldDiagramParamWHFrmControllerService1 } from '../../services/welddiagramparamwh_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'rootviewmodelmyadd1'
})
export class Modalcontainer0668welddiagramparamwhrootviewmodelmyadd1Handler extends CommandHandler {
    constructor(
        public _WeldDiagramParamWHFrmControllerService1: WeldDiagramParamWHFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('myadd', (context: CommandContext) => {
            const args = [];
            return this.invoke(this._WeldDiagramParamWHFrmControllerService1, 'myadd', args, context);
        });

    }
}