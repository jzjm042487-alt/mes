
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { LJLYSQLISTFrmControllerService as LJLYSQLISTFrmControllerService1 } from '../../services/ljlysqlist_frm_controller';
import { NavigationMiddlewareService as NavigationMiddlewareService1 } from '@farris/command-services';
import { ListDataService as ListDataService1 } from '@farris/command-services';
import { StateMachineService as StateMachineService1 } from '@farris/command-services';

@Injectable()
@NgCommandHandler({
    commandName: 'rootviewmodelmyload1'
})
export class rootviewmodelmyload1Handler extends CommandHandler {
    constructor(
        public _LJLYSQLISTFrmControllerService1: LJLYSQLISTFrmControllerService1,
        public _NavigationMiddlewareService1: NavigationMiddlewareService1,
        public _ListDataService1: ListDataService1,
        public _StateMachineService1: StateMachineService1
    ) {
        super();
    }

    schedule() {
        this.addTask('onClosing', (context: CommandContext) => {
            const args = [];
            return this.invoke(this._NavigationMiddlewareService1, 'onClosing', args, context);
        });

        this.addTask('load', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/filter}', 
                '{COMMAND~/params/sort}'
                    ];
            return this.invoke(this._ListDataService1, 'load', args, context);
        });

        this.addTask('transit', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/action}'
                    ];
            return this.invoke(this._StateMachineService1, 'transit', args, context);
        });

        this.addTask('myload', (context: CommandContext) => {
            const args = [];
            return this.invoke(this._LJLYSQLISTFrmControllerService1, 'myload', args, context);
        });

        this.addLink('onClosing', 'load', `1==1`);
        this.addLink('load', 'transit', `1==1`);
        this.addLink('transit', 'myload', `1==1`);
    }
}