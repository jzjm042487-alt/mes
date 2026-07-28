
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { WeldDiagramParamWHFrmControllerService as WeldDiagramParamWHFrmControllerService1 } from '../../services/welddiagramparamwh_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'momWeldPos2FieldValueChanged'
})
export class Modalcontainer0668welddiagramparamwhmomWeldPos2FieldValueChangedHandler extends CommandHandler {
    constructor(
        public _WeldDiagramParamWHFrmControllerService1: WeldDiagramParamWHFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('momWeldPos2FieldValueChanged', (context: CommandContext) => {
            const args = [];
            return this.invoke(this._WeldDiagramParamWHFrmControllerService1, 'momWeldPos2FieldValueChanged', args, context);
        });

    }
}