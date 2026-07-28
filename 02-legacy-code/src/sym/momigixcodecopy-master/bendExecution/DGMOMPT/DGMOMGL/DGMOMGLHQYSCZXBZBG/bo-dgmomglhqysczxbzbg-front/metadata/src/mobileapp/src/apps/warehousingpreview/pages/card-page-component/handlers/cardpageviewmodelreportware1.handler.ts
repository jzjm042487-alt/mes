
import { CommandHandler, CommandHandlerMeta, CommandContext } from '@farris/mobile-devkit';
import { StateMachineService } from '@farris/mobile-command-services';
import { CreateDataService } from '@farris/mobile-command-services';

import { WarehousingPreviewMfrmControllerService as WarehousingPreviewMfrmControllerService1 } from '../../../services/warehousingpreview_mfrm_controller';

@CommandHandlerMeta({
    commandName: 'cardpageviewmodelreportWare1'
})
export class CardpageviewmodelreportWare1Handler extends CommandHandler {
    constructor(
        public _WarehousingPreviewMfrmControllerService1: WarehousingPreviewMfrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('reportWare', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/save}', 
                '{COMMAND~/params/uuid}', 
                '{COMMAND~/params/MomBinBarCode}', 
                '{COMMAND~/params/MomCompletedQuantNo}'
                    ];
            return this.invoke(this._WarehousingPreviewMfrmControllerService1, 'reportWare', args, context);
        });

    }
}