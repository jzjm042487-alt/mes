
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { WeldDiagramParamWHFrmControllerService as WeldDiagramParamWHFrmControllerService1 } from '../../services/welddiagramparamwh_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'momPipelengthFieldValueChanged'
})
export class Modalcontainer0668welddiagramparamwhmomPipelengthFieldValueChangedHandler extends CommandHandler {
    constructor(
        public _WeldDiagramParamWHFrmControllerService1: WeldDiagramParamWHFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('momPipelengthFieldValueChanged', (context: CommandContext) => {
            const args = [];
            return this.invoke(this._WeldDiagramParamWHFrmControllerService1, 'momPipelengthFieldValueChanged', args, context);
        });

    }
}