
import {
    StaticProvider, Injector, Repository,
    ViewModel, BindingData, UIState, StateMachine, Form, ViewModelContext, COMMAND_HANDLERS_TOKEN
} from '@farris/mobile-devkit';
import { BEF_VIEWMODEL_PROVIDERS } from '@farris/mobile-bef';
import {
    LoadDataService,
    RemoveDataService,
    RouterService,
    CreateDataService,
    COMMAND_SERVICES_VIEWMODEL_PROVIDERS,
    CommandService,SaveDataService,
    CancelDataService,
    ApproveService,
    StateMachineService,
    AttachmentService,
    EditDataService,
    UpdateDataService,
    CcWorkService,
    ValidatorServices,
    BusinessAttachmentService,
    CheckDataService,
    DiscussionGroupService,
    DialogService,
    LoadingService,
    NotifyService,
    ToastService,
    JsBridgeService,
    VoVariableService,
    UIDataService
} from '@farris/mobile-command-services';
import { ModelRepository } from '../../models/model.repository'
import { MomReportTaskListMfrmControllerService as MomReportTaskListMfrmControllerService1 } from "../../services/momreporttasklist_mfrm_controller";

import { ListPageComponentForm } from "./list-page-component.form";
import { ListPageComponentUIState } from "./list-page-component.uistate";
import { ListPageComponentStateMachine } from "./list-page-component.statemachine";
import { ListPageComponentViewModel } from "./list-page-component.viewmodel";
import { LoadPageForListHandler } from "./handlers/loadpageforlist.handler";
import { LoadDataForListHandler } from "./handlers/loaddataforlist.handler";
import { OpenCardAndAddHandler } from "./handlers/opencardandadd.handler";
import { OpenCardAndEditHandler } from "./handlers/opencardandedit.handler";
import { RemoveByIdHandler } from "./handlers/removebyid.handler";
import { RemoveByIdsHandler } from "./handlers/removebyids.handler";
import { GoBackHandler } from "./handlers/goback.handler";
import { ListpageviewmodelNavigate1Handler } from "./handlers/listpageviewmodelnavigate1.handler";
import { ListpageviewmodelsendPageDatas1Handler } from "./handlers/listpageviewmodelsendpagedatas1.handler";
import {ListPageComponentBindingData} from "./list-page-component.bindingdata";

export const ListPageComponentProvider: StaticProvider[] = [
    { provide: Repository, useExisting: ModelRepository, deps: []},
    { provide: BindingData, useClass: ListPageComponentBindingData, deps: []},
    { provide: UIState, useClass: ListPageComponentUIState, deps: []},
    { provide: StateMachine, useClass: ListPageComponentStateMachine, deps: []},
    { provide: Form, useClass: ListPageComponentForm, deps: [ViewModelContext ] },
    { provide: ViewModel, useClass: ListPageComponentViewModel, deps: [Injector] },
    { provide: COMMAND_HANDLERS_TOKEN, useClass: LoadPageForListHandler, deps: [CommandService], multi: true},
    { provide: COMMAND_HANDLERS_TOKEN, useClass: LoadDataForListHandler, deps: [LoadDataService], multi: true},
    { provide: COMMAND_HANDLERS_TOKEN, useClass: OpenCardAndAddHandler, deps: [RouterService], multi: true},
    { provide: COMMAND_HANDLERS_TOKEN, useClass: OpenCardAndEditHandler, deps: [RouterService], multi: true},
    { provide: COMMAND_HANDLERS_TOKEN, useClass: RemoveByIdHandler, deps: [RemoveDataService], multi: true},
    { provide: COMMAND_HANDLERS_TOKEN, useClass: RemoveByIdsHandler, deps: [RemoveDataService], multi: true},
    { provide: COMMAND_HANDLERS_TOKEN, useClass: GoBackHandler, deps: [RouterService], multi: true},
    { provide: COMMAND_HANDLERS_TOKEN, useClass: ListpageviewmodelNavigate1Handler, deps: [RouterService], multi: true},
    { provide: COMMAND_HANDLERS_TOKEN, useClass: ListpageviewmodelsendPageDatas1Handler, deps: [MomReportTaskListMfrmControllerService1], multi: true},
    { provide: MomReportTaskListMfrmControllerService1, useClass: MomReportTaskListMfrmControllerService1, deps: [ViewModelContext]},
].concat(COMMAND_SERVICES_VIEWMODEL_PROVIDERS).concat(BEF_VIEWMODEL_PROVIDERS);