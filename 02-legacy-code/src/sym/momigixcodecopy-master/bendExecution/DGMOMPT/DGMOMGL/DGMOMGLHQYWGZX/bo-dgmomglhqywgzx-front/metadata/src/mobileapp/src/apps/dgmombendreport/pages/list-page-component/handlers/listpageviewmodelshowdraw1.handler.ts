
import { CommandHandler, CommandHandlerMeta, CommandContext } from '@farris/mobile-devkit';
import { StateMachineService } from '@farris/mobile-command-services';
import { CreateDataService } from '@farris/mobile-command-services';

import { DGMOMBendReportMfrmControllerService as DGMOMBendReportMfrmControllerService1 } from '../../../services/dgmombendreport_mfrm_controller';
import { RouterService as RouterService1 } from '@farris/mobile-command-services';

@CommandHandlerMeta({
    commandName: 'listpageviewmodelshowDraw1'
})
export class ListpageviewmodelshowDraw1Handler extends CommandHandler {
    constructor(
        public _DGMOMBendReportMfrmControllerService1: DGMOMBendReportMfrmControllerService1,
        public _RouterService1: RouterService1
    ) {
        super();
    }

    schedule() {
        this.addTask('showDraw', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/drawid}'
                    ];
            return this.invoke(this._DGMOMBendReportMfrmControllerService1, 'showDraw', args, context);
        });

        this.addTask('navigate', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/path}', 
                '{COMMAND~/params/queryParams}', 
                '{COMMAND~/params/backParams}', 
                '{COMMAND~/params/backPath}'
                    ];
            return this.invoke(this._RouterService1, 'navigate', args, context);
        });

        this.addLink('showDraw', 'navigate', `1==1`);
    }
}