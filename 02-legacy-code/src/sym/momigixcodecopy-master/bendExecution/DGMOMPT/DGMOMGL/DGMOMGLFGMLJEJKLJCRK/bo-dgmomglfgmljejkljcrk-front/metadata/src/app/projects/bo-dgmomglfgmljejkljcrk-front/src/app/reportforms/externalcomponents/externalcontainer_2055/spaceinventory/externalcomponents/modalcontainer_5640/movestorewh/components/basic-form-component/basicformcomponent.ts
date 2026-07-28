
import { Component, OnInit, Injector, AfterViewInit, OnDestroy, ViewChild, HostBinding, TemplateRef, ElementRef, ViewContainerRef, NgModuleFactory, Input, ComponentRef} from '@angular/core';
import { BehaviorSubject, of, Subject } from 'rxjs';
import { map, filter, switchMap } from 'rxjs/operators';
import { Form, FrameEvent, FrameEventBus, FrameComponent, FARRIS_DEVKIT_FRAME_PROVIDERS, ViewModel, COMMAND_HANDLERS_TOKEN, FRAME_ID, FORM_METADATA_ID_TOKEN, StateMachine, BindingData, Repository, UIState, NgSubscription, Declaration, EXCEPTION_HANDLER, NAMESPACE } from '@farris/devkit';
import { FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS, ComponentManagerService } from '@farris/command-services';
import { KeybindingService } from '@farris/command-services';
import { ActivatedRoute, ParamMap, Router } from '@angular/router';
import { FrmI18nSettingService } from '@gsp-sys/rtf-common';
import { DomSanitizer } from '@angular/platform-browser';
import { WEBAPI_PREFIX_TOKEN } from '@farris/ui-common';

import { FocusInvalidService } from '@farris/command-services';

import { LookupGridComponent } from '@farris/ui-lookup';

import { BefLookupRestService, DefaultComboHttpService } from '@farris/bef';
import { ServerSideToken } from '@farris/ui-lookup';
import { ComboServerSideToken } from '@farris/ui-combo-list';
import { WizardService, FarrisPageDetailComponent } from '@farris/ui-wizard';
import { LocalizationService } from "@farris/command-services";
import { __decorate, __metadata } from 'tslib';

import { Modalcontainer5640movestorewhBasicFormViewmodel } from '../../viewmodels/basicformviewmodel';
import { Modalcontainer5640movestorewhDGMOMGLWJLJYKMXRepository } from '../../models/dgmomglwjljykmxrepository';
import { Modalcontainer5640movestorewhLangService } from '../../lang/lang-pipe';

import { Modalcontainer5640movestorewhBasicFormViewmodelForm } from '../../viewmodels/form/basicformviewmodelform';
import { Modalcontainer5640movestorewhBasicFormViewmodelUIState } from '../../viewmodels/uistate/basicformviewmodeluistate';
import { Modalcontainer5640movestorewhmomGoodsAllocationInMomGoodsAllocationInMomGoodsAllocationBeforeShowHandler } from '../../viewmodels/handlers/momgoodsallocationinmomgoodsallocationinmomgoodsallocationbeforeshowhandler';
import { MoveStoreWHFrmControllerService as MoveStoreWHFrmControllerService1 } from '../../services/movestorewh_frm_controller';

@Component({
    selector: 'app-basicformcomponent',
    templateUrl: './basicformcomponent.html',
    styleUrls: ['./basicformcomponent.scss'],
    providers: [
        FARRIS_DEVKIT_FRAME_PROVIDERS,
        FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS,
        { provide: FRAME_ID, useValue: 'MoveStoreWH-ayei-component_movestorewh_basic-form-component' },
        { provide: BindingData, useClass: BindingData },
        { provide: Repository, useExisting: Modalcontainer5640movestorewhDGMOMGLWJLJYKMXRepository },
        Modalcontainer5640movestorewhLangService,
        { provide: NAMESPACE, useValue: 'MoveStoreWH-ayei-component_movestorewh' },        
    
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: Form, useClass: Modalcontainer5640movestorewhBasicFormViewmodelForm },
        { provide: UIState, useClass: Modalcontainer5640movestorewhBasicFormViewmodelUIState },
        MoveStoreWHFrmControllerService1,
        { provide: ViewModel, useClass: Modalcontainer5640movestorewhBasicFormViewmodel },
        { provide: EXCEPTION_HANDLER, useValue: null },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer5640movestorewhmomGoodsAllocationInMomGoodsAllocationInMomGoodsAllocationBeforeShowHandler, multi: true },
        ]
})
export class Modalcontainer5640movestorewhBasicFormComponent extends FrameComponent implements OnInit, AfterViewInit, OnDestroy {
    @ViewChild('momGoodsAllocationIn_MomGoodsAllocationIn_MomGoodsAllocation_0df5cdc1_1uzv')
    momGoodsAllocationIn_MomGoodsAllocationIn_MomGoodsAllocation_0df5cdc1_1uzv: LookupGridComponent;
            

    @HostBinding('class')
    cls = 'f-struct-wrapper ';
    public viewModel: Modalcontainer5640movestorewhBasicFormViewmodel;
    lang: string ="";
    size: any = {};
    enabledLanguageList: any[] = [];
    constructor(
        private wizardSer: WizardService,
        private keybindingService: KeybindingService,
        private langService: Modalcontainer5640movestorewhLangService,
        private route: ActivatedRoute,
        private router: Router,
        private rootElement: ElementRef,
        private localizationService: LocalizationService,
        private frmI18nSettingService: FrmI18nSettingService,
        private focusInvalidService: FocusInvalidService,
        private componentManagerService: ComponentManagerService,
        private sanitizer: DomSanitizer,
        public injector: Injector
    ) {
        super(injector);
        this.lang = localStorage.getItem('languageCode') || "zh-CHS";
        this.viewModel.verifycationChanged.subscribe((verifyInformations: any) => {
            this.focusInvalidService.focusInvalidInput(verifyInformations, this.rootElement);
        });

        if (this.frmI18nSettingService) {
            const i18nSetting = this.frmI18nSettingService.getSetting();
            if (i18nSetting && i18nSetting.languages && i18nSetting.languages.length > 0) {
                i18nSetting.languages.forEach((item) => {
                    this.enabledLanguageList.push({
                        code: item.code,
                        name: item.name
                    });
                });
            } else {
                console.warn("get current enable languages is null. if this occurs,please ensure the form into the framework.");
                this.enabledLanguageList.push({ "code": "en", "name": "English" });
                this.enabledLanguageList.push({ "code": "zh-CHS", "name": "中文简体" });
            }
        }
    }
    ngOnInit() {
            
        if (this.keybindingService) {
            this.viewModel.keybindingMap.forEach((keyBinding, method) => {
                this.keybindingService.register(keyBinding, () => {
                    return this.viewModel[method]();
                });
            });
        }
        this.onFormLoad(); 
    }

    ngAfterViewInit(): void {
        super.ngAfterViewInit();
        this.componentManagerService.appendControl('momGoodsAllocationIn_MomGoodsAllocationIn_MomGoodsAllocation_0df5cdc1_1uzv', this.momGoodsAllocationIn_MomGoodsAllocationIn_MomGoodsAllocation_0df5cdc1_1uzv);
    }

    ngOnDestroy(): void {
        // 增加表单的自我销毁
        this.context.dispose && this.context.dispose();
        this.context = null;
        this.subscription = null;
        this.declaration = null;
        this.wizardSer = null;
        this.keybindingService = null;
        this.langService = null;
        this.route = null;
        this.router = null;
        this.rootElement = null;
        this.localizationService = null;
        this.frmI18nSettingService = null;
        
        this.focusInvalidService = null;
        this.sanitizer = null;
        this.injector = null;
        this.enabledLanguageList = [];

    }

    handleSizeChange(size: any) {
        this.size = size;
    } 

    public onFormLoad() {
    } 
    momGoodsAllocationInMomGoodsAllocationInMomGoodsAllocation0df5cdc11uzvLookupPicking = (data) => {
        return this.viewModel.momGoodsAllocationInMomGoodsAllocationInMomGoodsAllocationBeforeShow.call(this, data);
    }; 
    tabsToolbarStates = {
    };
    tabsToolbarVisibleStates = {
    };
    SectionbasicformsectionMainTitle = this.langService.transform("externalcontainer_2055_spaceinventory_modalcontainer_5640_movestorewh_Section/basic-form-section/mainTitle", this.lang, "");
    SectionbasicformsectionSubTitle = this.langService.transform("externalcontainer_2055_spaceinventory_modalcontainer_5640_movestorewh_Section/basic-form-section/subTitle", this.lang, "");
    LookupEditmomGoodsAllocationInMomGoodsAllocationInMomGoodsAllocation0df5cdc11uzvDialogTitle = this.langService.transform("externalcontainer_2055_spaceinventory_modalcontainer_5640_movestorewh_LookupEdit/momGoodsAllocationIn_MomGoodsAllocationIn_MomGoodsAllocation_0df5cdc1_1uzv/dialogTitle", this.lang, "");
    momGoodsAllocationIn_MomGoodsAllocationIn_MomGoodsAllocation_0df5cdc1_1uzv_PlaceHolder = this.langService.transform("externalcontainer_2055_spaceinventory_modalcontainer_5640_movestorewh_LookupEdit/momGoodsAllocationIn_MomGoodsAllocationIn_MomGoodsAllocation_0df5cdc1_1uzv/placeHolder", this.lang, "");
    momGoodsAllocationIn_MomGoodsAllocationIn_MomGoodsAllocation_0df5cdc1_1uzvQuickSelect = {
        "enable": false,
        "showItemsCount": 10,
        "showMore": true
    }

    moveNumber_1a711bb5_626k_PlaceHolder = this.langService.transform("externalcontainer_2055_spaceinventory_modalcontainer_5640_movestorewh_NumericBox/moveNumber_1a711bb5_626k/placeHolder", this.lang, "");
    moveNumber1a711bb5626kTextOptions = {
        "type": "number",
        "useThousands": true,
        "precision": 2,
    }
    momReservoirAreaIn_MomReservoirAreaIn_MomReservoirAreaName_e5db839c_90bt_PlaceHolder = this.langService.transform("externalcontainer_2055_spaceinventory_modalcontainer_5640_movestorewh_TextBox/momReservoirAreaIn_MomReservoirAreaIn_MomReservoirAreaName_e5db839c_90bt/placeHolder", this.lang, "");
    momBoxNoIn_1c11cff7_d14a_PlaceHolder = this.langService.transform("externalcontainer_2055_spaceinventory_modalcontainer_5640_movestorewh_TextBox/momBoxNoIn_1c11cff7_d14a/placeHolder", this.lang, "");
}