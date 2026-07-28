
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { LJLYSQLISTFrmControllerService as LJLYSQLISTFrmControllerService1 } from '../../services/ljlysqlist_frm_controller';
import { ChangeItemService as ChangeItemService1 } from '@farris/command-services';
import { ListDataService as ListDataService1 } from '@farris/command-services';
import { StateMachineService as StateMachineService1 } from '@farris/command-services';

@Injectable()
@NgCommandHandler({
    commandName: 'rootMysearch_11'
})
export class rootMysearch_11Handler extends CommandHandler {
    constructor(
        public _LJLYSQLISTFrmControllerService1: LJLYSQLISTFrmControllerService1,
        public _ChangeItemService1: ChangeItemService1,
        public _ListDataService1: ListDataService1,
        public _StateMachineService1: StateMachineService1
    ) {
        super();
    }

    schedule() {
        this.addTask('filter', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/filter}', 
                '{COMMAND~/params/sort}'
                    ];
            return this.invoke(this._ListDataService1, 'filter', args, context);
        });

        this.addTask('setRepository', (context: CommandContext) => {
            const args = [];
            return this.invoke(this._ChangeItemService1, 'setRepository', args, context);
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

        this.addLink('filter', 'setRepository', `1==1`);
        this.addLink('setRepository', 'transit', `1==1`);
        this.addLink('transit', 'myload', `1==1`);
    }
}