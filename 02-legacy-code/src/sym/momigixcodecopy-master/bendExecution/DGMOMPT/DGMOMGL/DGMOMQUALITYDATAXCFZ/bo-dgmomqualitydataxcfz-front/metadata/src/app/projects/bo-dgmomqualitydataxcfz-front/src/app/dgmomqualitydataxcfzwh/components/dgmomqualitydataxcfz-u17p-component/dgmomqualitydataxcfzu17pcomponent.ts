
import { Component, OnInit, Injector, AfterViewInit, OnDestroy, ViewChild, HostBinding, TemplateRef, ElementRef, ViewContainerRef, NgModuleFactory, Input, ComponentRef} from '@angular/core';
import { BehaviorSubject, of, Subject } from 'rxjs';
import { map, filter, switchMap } from 'rxjs/operators';
import { Form, FrameEvent, FrameEventBus, FrameComponent, FARRIS_DEVKIT_FRAME_PROVIDERS, ViewModel, COMMAND_HANDLERS_TOKEN, FRAME_ID, StateMachine, BindingData, Repository, UIState, NgSubscription, Declaration, EXCEPTION_HANDLER, NAMESPACE } from '@farris/devkit';
import { FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS, ComponentManagerService } from '@farris/command-services';
import { KeybindingService } from '@farris/command-services';
import { ActivatedRoute, ParamMap, Router } from '@angular/router';
import { FrmI18nSettingService } from '@gsp-sys/rtf-common';
import { DomSanitizer } from '@angular/platform-browser';

import { FocusInvalidService } from '@farris/command-services';

import { BefLookupRestService, DefaultComboHttpService } from '@farris/bef';
import { ServerSideToken } from '@farris/ui-lookup';
import { ComboServerSideToken } from '@farris/ui-combo-list';
import { WizardService, FarrisPageDetailComponent } from '@farris/ui-wizard';
import { LocalizationService } from "@farris/command-services";
import { __decorate, __metadata } from 'tslib';

import { DgmomqualitydataxcfzU17pComponentViewmodel } from '../../viewmodels/dgmomqualitydataxcfzu17pcomponentviewmodel';
import { DGMOMQUALITYDATAXCFZRepository } from '../../models/dgmomqualitydataxcfzrepository';
import { LangService } from '../../lang/lang-pipe';

import { DgmomqualitydataxcfzU17pComponentViewmodelForm } from '../../viewmodels/form/dgmomqualitydataxcfzu17pcomponentviewmodelform';
import { DgmomqualitydataxcfzU17pComponentViewmodelUIState } from '../../viewmodels/uistate/dgmomqualitydataxcfzu17pcomponentviewmodeluistate';
import { momGroupingTypeValueChangedHandler } from '../../viewmodels/handlers/momgroupingtypevaluechangedhandler';
import { DGMOMQUALITYDATAXCFZWHFrmControllerService as DGMOMQUALITYDATAXCFZWHFrmControllerService1 } from '../../services/dgmomqualitydataxcfzwh_frm_controller';

@Component({
    selector: 'app-dgmomqualitydataxcfzu17pcomponent',
    templateUrl: './dgmomqualitydataxcfzu17pcomponent.html',
    styleUrls: ['./dgmomqualitydataxcfzu17pcomponent.scss'],
    providers: [
        FARRIS_DEVKIT_FRAME_PROVIDERS,
        FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS,
        { provide: FRAME_ID, useValue: 'dgmomqualitydataxcfz-u17p-component' },
        { provide: BindingData, useClass: BindingData },
        { provide: Repository, useExisting: DGMOMQUALITYDATAXCFZRepository },
        LangService,
        { provide: NAMESPACE, useValue: '' },
    
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: Form, useClass: DgmomqualitydataxcfzU17pComponentViewmodelForm },
        { provide: UIState, useClass: DgmomqualitydataxcfzU17pComponentViewmodelUIState },
        DGMOMQUALITYDATAXCFZWHFrmControllerService1,
        { provide: ViewModel, useClass: DgmomqualitydataxcfzU17pComponentViewmodel },
        { provide: EXCEPTION_HANDLER, useValue: null },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: momGroupingTypeValueChangedHandler, multi: true },
]
})
export class DgmomqualitydataxcfzU17pComponent extends FrameComponent implements OnInit, AfterViewInit, OnDestroy {

    @HostBinding('class')
    cls = 'f-struct-wrapper ';
    public viewModel: DgmomqualitydataxcfzU17pComponentViewmodel;
    lang: string ="";
    size: any = {};
    enabledLanguageList: any[] = [];
    constructor(
        private wizardSer: WizardService,
        private keybindingService: KeybindingService,
        private langService: LangService,
        private route: ActivatedRoute,
        private router: Router,
        private rootElement: ElementRef,
        private localizationService: LocalizationService,
        private frmI18nSettingService: FrmI18nSettingService,
        private focusInvalidService: FocusInvalidService,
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
    tabsToolbarStates = new BehaviorSubject({});
    tabsToolbarVisibleStates = new BehaviorSubject({});
    Sectiondgmomqualitydataxcfzu17pformsectionMainTitle = this.langService.transform("Section/dgmomqualitydataxcfz-u17p-form-section/mainTitle", this.lang, "项次分组");
    Sectiondgmomqualitydataxcfzu17pformsectionSubTitle = this.langService.transform("Section/dgmomqualitydataxcfz-u17p-form-section/subTitle", this.lang, "");
    GroupingType_f038e4c1_pc1wEnumData = [
        {
            "name": this.langService.transform("EnumField/GroupingType_f038e4c1_pc1w/enumData/1", this.lang, "检查项目分组"),
            "value": "1"
        },
        {
            "name": this.langService.transform("EnumField/GroupingType_f038e4c1_pc1w/enumData/2", this.lang, "探伤项目分组"),
            "value": "2"
        },
        {
            "name": this.langService.transform("EnumField/GroupingType_f038e4c1_pc1w/enumData/3", this.lang, "生产项目分组"),
            "value": "3"
        },
        {
            "name": this.langService.transform("EnumField/GroupingType_f038e4c1_pc1w/enumData/4", this.lang, "缺陷项目分组"),
            "value": "4"
        },
        {
            "name": this.langService.transform("EnumField/GroupingType_f038e4c1_pc1w/enumData/5", this.lang, "评片项目分组"),
            "value": "5"
        }
    ];
    groupingType_f038e4c1_pc1w_PlaceHolder = this.langService.transform("EnumField/GroupingType_f038e4c1_pc1w/placeHolder", this.lang, "");
}